# Phan tich loi JwtAuthenticationFilter

## Van de chinh

Trong phuong thuc `doFilterInternal`, co 2 loi chinh:

**Loi 1: Truyen null vao validateToken**

```java
tokenProvider.validateToken(jwt, null)
```

Phuong thuc `validateToken` trong `JwtTokenProvider` yeu cau 2 tham so: token va `UserDetails`.
No can `UserDetails` de kiem tra `username` lay tu JWT co trung voi `username` trong `UserDetails` hay khong.
Khi truyen `null`, lenh `userDetails.getUsername()` ben trong `validateToken` se nem `NullPointerException`,
hoac phuong thuc tra ve `false`. Ket qua la khoi if ben trong khong bao gio duoc thuc hien.

**Loi 2: Khong thiet lap Authentication vao SecurityContextHolder**

```java
UserDetails userDetails = userDetailsService.loadUserByUsername(username);
// Thieu phan thiet lap SecurityContextHolder
```

Ngay ca khi `loadUserByUsername` duoc goi thanh cong, code khong tao `UsernamePasswordAuthenticationToken`
va khong set vao `SecurityContextHolder`. Vi the Spring Security khong biet nguoi dung da dang nhap,
dan den loi 403 Forbidden khi truy cap API duoc bao ve.

## Thu tu xu ly dung

1. Lay JWT tu header Authorization
2. Kiem tra JWT co van ban hay khong
3. Lay `username` tu JWT (chua can validate vi chua co UserDetails)
4. Tai `UserDetails` tu database qua `userDetailsService.loadUserByUsername(username)`
5. Goi `validateToken(jwt, userDetails)` voi UserDetails day du
6. Neu hop le, tao `UsernamePasswordAuthenticationToken` va set vao `SecurityContextHolder`
7. Goi `filterChain.doFilter` de tiep tuc xu ly request
