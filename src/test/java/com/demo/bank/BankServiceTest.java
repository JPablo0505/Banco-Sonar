package com.demo.bank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankServiceTest {

    private BankService service;

    @BeforeEach
    void setUp() {
        service = new BankService();

        BankAccount account = new BankAccount("ACC-001", "Carlos", 100000.0, "SAVINGS");
        service.accounts.add(account);

        BankAccount blocked = new BankAccount("ACC-002", "Ana", 50000.0, "CHECKING");
        blocked.setBlocked(true);
        service.accounts.add(blocked);
    }

    @Test
    void loginValidCredentials() {
        assertTrue(service.login("admin", "1234"));
    }

    @Test
    void loginWrongPassword() {
        assertFalse(service.login("admin", "wrong"));
    }

    @Test
    void loginUnknownUser() {
        assertFalse(service.login("nobody", "1234"));
    }

    @Test
    void depositSuccess() {
        String result = service.processTransaction("ACC-001", "DEPOSIT", 50000.0, "USER");
        assertEquals("OK", result);
    }

    @Test
    void depositExceedsLimit() {
        String result = service.processTransaction("ACC-001", "DEPOSIT", 6000000.0, "USER");
        assertEquals("LIMIT", result);
    }

    @Test
    void withdrawAdminSuccess() {
        String result = service.processTransaction("ACC-001", "WITHDRAW", 200000.0, "ADMIN");
        assertEquals("OK", result);
    }

    @Test
    void withdrawUserInsufficientFunds() {
        String result = service.processTransaction("ACC-001", "WITHDRAW", 500000.0, "USER");
        assertEquals("INSUFFICIENT", result);
    }

    @Test
    void transactionBlockedAccount() {
        String result = service.processTransaction("ACC-002", "DEPOSIT", 1000.0, "USER");
        assertEquals("BLOCKED", result);
    }

    @Test
    void transactionAccountNotFound() {
        String result = service.processTransaction("ACC-999", "DEPOSIT", 1000.0, "USER");
        assertEquals("NOT_FOUND", result);
    }

    @Test
    void calculateInterestSavingsLowBalance() {
        BankAccount account = new BankAccount("X", "Test", 500000.0, "SAVINGS");
        assertEquals(15000.0, service.calculateInterest(account), 0.001);
    }

    @Test
    void calculateInterestSavingsMidBalance() {
        BankAccount account = new BankAccount("X", "Test", 2000000.0, "SAVINGS");
        assertEquals(100000.0, service.calculateInterest(account), 0.001);
    }

    @Test
    void calculateInterestNull() {
        assertEquals(0.0, service.calculateInterest(null), 0.001);
    }

    @Test
    void validateAccountActive() {
        assertTrue(service.validateAccount("ACC-001"));
    }

    @Test
    void validateAccountBlocked() {
        assertFalse(service.validateAccount("ACC-002"));
    }
}
