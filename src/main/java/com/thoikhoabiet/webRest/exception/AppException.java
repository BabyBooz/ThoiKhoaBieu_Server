package com.thoikhoabiet.webRest.exception;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppException extends RuntimeException {
  private EnumCode errorCode;

  public AppException(EnumCode errorCode) {
    super(errorCode.getMessage());
    this.errorCode = errorCode;
  }

}
