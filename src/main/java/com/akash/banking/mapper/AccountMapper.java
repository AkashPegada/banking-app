package com.akash.banking.mapper;

import com.akash.banking.accountdto.AccountDto;
import com.akash.banking.entity.Account;

public class AccountMapper {

//    public static Account mapToAccount(AccountDto accountDto){
//        Account account=new Account(
//                accountDto.getId(),
//                accountDto.getAccountHolderName(),
//                accountDto.getBalance()
//        );
//        return account;
        public static Account mapToAccount(AccountDto accountDto){
            //by using record the methods can be called just by the variable names instead of getter methods
            Account account=new Account(
                    accountDto.id(),
                    accountDto.accountHolderName(),
                    accountDto.balance()
            );
            return account;
    }

    public static AccountDto mapToAccountDto(Account account){
        AccountDto accountDto=new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }
}
