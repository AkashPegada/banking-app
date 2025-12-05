package com.akash.banking.service.impl;

import com.akash.banking.accountdto.AccountDto;
import com.akash.banking.entity.Account;
import com.akash.banking.exception.AccountException;
import com.akash.banking.mapper.AccountMapper;
import com.akash.banking.repository.AccountRepository;
import com.akash.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;

    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account= AccountMapper.mapToAccount(accountDto);
        Account  savedAccount= accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
       Account account= accountRepository.findById(id)
                .orElseThrow(()-> new AccountException("Account doesn't exist with given Id"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {
        Account account= accountRepository.findById(id)
                .orElseThrow(()-> new AccountException("Account doesn't exist with given Id"));

        double total = account.getBalance() + amount;
        account.setBalance(total);
        Account savedAccount= accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account= accountRepository.findById(id)
                .orElseThrow(()-> new AccountException("Account doesn't exist with given Id"));

        if(account.getBalance() < amount){
            throw new RuntimeException("insufficient balance ");
        }
        double total = account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount= accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
       List<Account> accounts= accountRepository.findAll();
       return accounts.stream().map((account)-> AccountMapper.mapToAccountDto(account))
               .collect(Collectors.toList());

    }

    @Override
    public void delete(Long id) {
        Account account= accountRepository.findById(id)
                .orElseThrow(()-> new AccountException("Account doesn't exist with given Id"));

        accountRepository.deleteById(id);
    }
}
