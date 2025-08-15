
package com.bank.exception;

public abstract class BankOperationException extends Exception {
  public BankOperationException(String message) {
    super(message);
  }

  public abstract String getUserFriendlyMessage();
}