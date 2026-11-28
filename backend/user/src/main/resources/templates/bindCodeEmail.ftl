<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"/>
<meta name="viewport" content="width=device-width, initial-scale=1.0"/>
<title>Email verification</title>
</head>
<body style="margin:0;padding:0;background:#f5f7fa;font-family:Arial,Helvetica,'Microsoft YaHei',sans-serif;">
  <div style="max-width:520px;margin:28px auto;background:#ffffff;border-radius:10px;padding:32px 36px;box-shadow:0 1px 4px rgba(0,0,0,0.06);">
    <h2 style="margin:0 0 10px;color:#111827;font-size:20px;">Email verification / 邮箱验证</h2>
    <p style="margin:0 0 6px;color:#4b5563;font-size:14px;line-height:22px;">
      您好，您正在注册新账号，请在注册页面输入下面的验证码完成验证。
    </p>
    <p style="margin:0 0 16px;color:#4b5563;font-size:14px;line-height:22px;">
      You are creating a new account. Enter the verification code below to continue:
    </p>
    <div style="margin:20px 0;padding:18px 10px;background:#f3f4f6;border-radius:8px;text-align:center;font-size:32px;font-weight:bold;letter-spacing:10px;color:#2563eb;">
      ${code}
    </div>
    <p style="margin:0 0 6px;color:#4b5563;font-size:13px;line-height:20px;">
      验证码 10 分钟内有效，请勿转发给任何人，包括客服人员。
    </p>
    <p style="margin:0 0 18px;color:#4b5563;font-size:13px;line-height:20px;">
      The code is valid for 10 minutes. Please do not share it with anyone, including customer service.
    </p>
    <p style="margin:0;padding-top:14px;border-top:1px solid #e5e7eb;color:#9ca3af;font-size:12px;line-height:18px;">
      This is an automated message, please do not reply.<br/>
      &copy; ${year} All rights reserved.
    </p>
  </div>
</body>
</html>
