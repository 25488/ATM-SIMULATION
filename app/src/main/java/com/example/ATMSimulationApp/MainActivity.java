package com.example.ATMSimulationApp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // Instance of accountDetails to store user account information
    private accountDetails myAccount;
    // User Interface components
    private EditText etAmount, etAccountName, etAccountNumber;
    private TextView tvResult;
    private Button btnCreateAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI elements
        etAccountName = findViewById(R.id.etAccountName);
        etAccountNumber = findViewById(R.id.etAccountNumber);
        etAmount = findViewById(R.id.etAmount);
        tvResult = findViewById(R.id.tvResult);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        Button btnDeposit = findViewById(R.id.btnDeposit);
        Button btnWithdraw = findViewById(R.id.btnWithdraw);
        Button btnCheckBalance = findViewById(R.id.btnCheckBalance);
        Button btnViewTransactions = findViewById(R.id.btnViewTransactions);

        // Disable ATM actions until account is created
        setButtonsEnabled(false);

        // Create Account Button Listener
        btnCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etAccountName.getText().toString().trim();
                String number = etAccountNumber.getText().toString().trim();

                if (!name.isEmpty() && !number.isEmpty()) {
                    myAccount = new accountDetails(name, number);
                    tvResult.setText("Account created for " + name);
                    setButtonsEnabled(true);
                } else {
                    tvResult.setText("Please enter both name and account number.");
                }
            }
        });

        // Deposit Button Listener
        btnDeposit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleDeposit();
            }
        });

        // Withdraw Button Listener
        btnWithdraw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleWithdraw();
            }
        });

        // Check Balance Button Listener
        btnCheckBalance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleCheckBalance();
            }
        });

        // View Transactions Button Listener
        btnViewTransactions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleViewTransactions();
            }
        });
    }

    private void handleDeposit() {
        double amount = getAmountInput();
        if (amount > 0) {
            myAccount.deposit(amount);
            tvResult.setText("Deposited KES " + amount);
        } else {
            tvResult.setText("Invalid deposit amount");
        }
    }

    private void handleWithdraw() {
        double amount = getAmountInput();
        if (amount > 0) {
            myAccount.withdraw(amount);
            tvResult.setText("Withdrew KES " + amount);
        } else {
            tvResult.setText("Invalid withdraw amount");
        }
    }

    private void handleCheckBalance() {
        tvResult.setText("Balance: KES " + myAccount.getBalance());
    }

    private void handleViewTransactions() {
        tvResult.setText("Transaction History: " + myAccount.getTransactionHistory());
    }
    // Retrieves and validates the amount entered by the user
    private double getAmountInput() {
        String input = etAmount.getText().toString();
        if (!input.isEmpty()) {
            return Double.parseDouble(input);
        }
        return 0; // Return 0 if no valid input is provided
    }
    // Enables or disables ATM operation buttons based on account status
    private void setButtonsEnabled(boolean enabled) {
        findViewById(R.id.btnDeposit).setEnabled(enabled);
        findViewById(R.id.btnWithdraw).setEnabled(enabled);
        findViewById(R.id.btnCheckBalance).setEnabled(enabled);
        findViewById(R.id.btnViewTransactions).setEnabled(enabled);
    }
}