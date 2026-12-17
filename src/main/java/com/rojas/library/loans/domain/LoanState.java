package com.rojas.library.loans.domain;


/**
 * The state of the loans
 */
public enum LoanState {

    /**
     * If the loan isn't returned
     */
    ACTIVE,

    /**
     * If the loan is returned
     */
    RETURNED,
    DELETED
}