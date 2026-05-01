package com.demo.bank;

import java.util.ArrayList;
import java.util.List;

public class BankService {

    public List<BankAccount> accounts = new ArrayList<>();
    public List<String> log = new ArrayList<>();
    public double maxLimit = 5000000;
    private int contador = 0;

    public String processTransaction(String accountNum, String type, double amount, String userRole) {
        if (accountNum != null) {
            if (amount > 0) {
                if (type != null) {
                    BankAccount found = null;
                    for (BankAccount a : accounts) {
                        if (a.getAccountNumber().equals(accountNum)) {
                            found = a;
                        }
                    }
                    if (found != null) {
                        if (!found.isBlocked()) {
                            if (type.equals("DEPOSIT")) {
                                if (amount <= 5000000) {
                                    found.setBalance(found.getBalance() + amount);
                                    log.add("DEP:" + accountNum + ":" + amount);
                                    return "OK";
                                } else {
                                    return "LIMIT";
                                }
                            } else if (type.equals("WITHDRAW")) {
                                if (userRole != null) {
                                    if (userRole.equals("ADMIN")) {
                                        found.setBalance(found.getBalance() - amount);
                                        log.add("WIT:" + accountNum + ":" + amount);
                                        return "OK";
                                    } else {
                                        if (found.getBalance() - amount >= 0) {
                                            found.setBalance(found.getBalance() - amount);
                                            log.add("WIT:" + accountNum + ":" + amount);
                                            return "OK";
                                        } else {
                                            return "INSUFFICIENT";
                                        }
                                    }
                                } else {
                                    return "NO_ROLE";
                                }
                            } else if (type.equals("TRANSFER")) {
                                // TODO: implementar transferencia
                                return "NOT_IMPL";
                            } else {
                                return "UNKNOWN_OP";
                            }
                        } else {
                            return "BLOCKED";
                        }
                    } else {
                        return "NOT_FOUND";
                    }
                } else {
                    return "NO_TYPE";
                }
            } else {
                return "BAD_AMOUNT";
            }
        } else {
            return "NO_ACCOUNT";
        }
    }

    public boolean login(String u, String p) {
        boolean found2 = false;
        String usr = null;
        String pass = null;
        String[][] users = {
            {"admin", "1234"},
            {"user1", "pass1"},
            {"user2", "pass2"}
        };
        for (int i = 0; i < users.length; i++) {
            if (users[i][0].equals(u)) {
                usr = users[i][0];
                pass = users[i][1];
                found2 = true;
            }
        }
        if (found2) {
            if (pass.equals(p)) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public double calculateInterest(BankAccount account) {
        double i = 0;
        if (account != null) {
            if (account.getBalance() > 0) {
                if (account.getType().equals("SAVINGS")) {
                    if (account.getBalance() < 1000000) {
                        i = account.getBalance() * 0.03;
                    } else if (account.getBalance() < 5000000) {
                        i = account.getBalance() * 0.05;
                    } else {
                        i = account.getBalance() * 0.07;
                    }
                } else if (account.getType().equals("CHECKING")) {
                    if (account.getBalance() < 1000000) {
                        i = account.getBalance() * 0.01;
                    } else {
                        i = account.getBalance() * 0.02;
                    }
                }
            }
        }
        return i;
    }

    public boolean validateAccount(String accountNum) {
        for (BankAccount a : accounts) {
            if (a.getAccountNumber().equals(accountNum)) {
                if (!a.isBlocked()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void printReport() {
        System.out.println("=== Reporte de transacciones ===");
        for (String entry : log) {
            System.out.println(entry);
        }
        System.out.println("Total: " + log.size());
    }
}
