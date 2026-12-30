package com.atguigu.schedule.common;

public enum ResultCodeEnum {
    SUCCESS(200, "success"),
    USERNAME_ERROR(501, "usernameError"),
    PASSWORD_ERROR(503, "passwordError"),
    NOTLOGIN(504, "notLogin"),
    USERNAME_USED(505, "userNameUsed");

    /*
     * 枚举对象的属性。
     * code：业务状态码。
     * message：对应的业务提示信息。
     * 每个枚举常量都可以拥有自己的 code 和 message。
     */
    private Integer code;
    private String message;

    /*
     * 枚举构造方法。
     * 每定义一个枚举常量，都会调用这个构造方法创建对应的枚举对象。
     * 例如：
     * SUCCESS(200, "success") 会将 200 和 success 分别传递给 code 和 message。
     * USERNAME_ERROR(501, "usernameError") 同样会调用这个构造方法。
     *
     * 枚举构造方法不能使用 public 或 protected 修饰，
     * 不写访问修饰符时，枚举构造方法默认具有 private 访问权限。
     */
    private ResultCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
