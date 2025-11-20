package dev.sorokin.account;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AccountTransferService {

    private static final Logger log = LoggerFactory.getLogger(AccountTransferService.class);

    public AccountTransferService() {
    }

    public void makeTransfer(
            Account accountFrom,
            Account accountTo,
            int amount
    ) {
        var firstLock = accountFrom.hashCode() <= accountTo.hashCode()
                ? accountFrom : accountTo;
        var secondLock = firstLock == accountFrom
                ? accountTo : accountFrom;

        synchronized (firstLock) {
            synchronized (secondLock) {
                log.info("Transfer from acc {} to acc {}", accountFrom.getId(), accountTo.getId());
                accountFrom.setBalance(accountFrom.getBalance() - amount);
                accountTo.setBalance(accountFrom.getBalance() + amount);
            }
        }
    }

}