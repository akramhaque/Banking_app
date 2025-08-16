package com.banking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.service.AccountService;

@RestController
@RequestMapping("/api")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/accounts")
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @GetMapping("/balance/{accountNumber}")
    public Double getBalance(@PathVariable Long accountNumber) {
        return accountService.getBalance(accountNumber);
    }

    @GetMapping("/transactions/{accountNumber}")
    public List<Transaction> getTransactions(@PathVariable Long accountNumber) {
        return accountService.getTransactions(accountNumber);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferRequest request) {
        accountService.transferMoney(
                request.getFromAccountnumber(),
                request.getToAccountnumber(),
                request.getAmount()
        );
        return "Transfer successful";
    }

}

class TransferRequest {
    private Long fromAccountnumber;
    private Long toAccountnumber;
    private Double amount;

    public Long getFromAccountnumber() { return fromAccountnumber; }
    public void setFromAccountnumber(Long fromAccountnumber) { this.fromAccountnumber = fromAccountnumber; }
    public Long getToAccountnumber() { return toAccountnumber; }
    public void setToAccountnumber(Long toAccountnumber) { this.toAccountnumber = toAccountnumber; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
