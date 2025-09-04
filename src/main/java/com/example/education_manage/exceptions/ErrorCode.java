package com.example.education_manage.exceptions;

public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(1001, "Bạn đã gặp lỗi gì đó !!!"),
    EMAIL_ALREADY_EXISTS(1002,"Email đã tồn tại"),
    PHONE_NUMBER_ALREADY_EXISTS(1003,"Số điện thoại đã tồn tại"),
    USER_EXISTED(1004, "User không tồn tại !!!"),
    INVALID_PASSWORD(1005, "Mật khẩu không hợp lệ!"),
    TOKEN_NOT_GENERATE(1006, "Không thể refresh token!"),
    SUBJECT_EXISTED(1007, "Môn học không tồn tại !!!"),
    ROOM_EXISTED(1008, "Phòng học không tồn tại !!!"),
    ;

    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
