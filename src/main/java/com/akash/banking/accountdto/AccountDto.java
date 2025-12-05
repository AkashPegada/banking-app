package com.akash.banking.accountdto;

import lombok.AllArgsConstructor;
import lombok.Data;

//@Data
//@AllArgsConstructor
//public class AccountDto {
//
//    private Long id;
//    private String accountHolderName;
//    private double balance;
//}

// using of record to reduce the boilerplate code as by default all the methods are automatically provided by record
// the arguments in the record objects are by default of type final as they are immutable
public record AccountDto(Long id,
                         String accountHolderName,
                         double balance) {
}
