package org.example.ex_03.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    private Long id;
    private String transactionCode;
    private Double amount;
    private String currency;
    private String type;
}

