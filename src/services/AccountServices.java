package services;

import models.Account;

public interface AccountServices {
    Account createAccount();
    Account findAccountByPhone(String phone);
    void saveAccount(Account ac);
}
