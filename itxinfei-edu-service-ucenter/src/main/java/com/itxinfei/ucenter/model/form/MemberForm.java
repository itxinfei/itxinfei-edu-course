package com.itxinfei.ucenter.model.form;

import lombok.Data;

import java.io.Serializable;

/**
 * @className: MemberForm
 * @description: 会员表单对象
 * @author itxinfei（心飞为你飞）
 * @create: 2020-05-16 16:48
 */

@Data
public class MemberForm implements Serializable {

    private String nickname;

    private String mobile;

    private String password;

    private String code;
}
