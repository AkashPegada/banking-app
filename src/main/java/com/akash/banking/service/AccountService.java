package com.akash.banking.service;

import com.akash.banking.accountdto.AccountDto;

import java.util.List;

public interface AccountService {
   AccountDto createAccount(AccountDto accountDto);
   AccountDto getAccountById(Long id);
   AccountDto deposit(Long id, double amount);
   AccountDto withdraw(Long id, double amount);
   List<AccountDto> getAllAccounts();
   void delete(Long id);

}
