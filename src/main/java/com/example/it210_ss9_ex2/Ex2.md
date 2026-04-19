Cơ chế của @CookieValue: 
-Mặc định required = true   
-Nếu cookie không tồn tại sẽ ném exception luôn
Khi người dùng truy cập lần đầu sẽ không có cookie nên sẽ không gọi method mà ném ngoại lệ MissingRequestCookieException
-> Code không bao giờ chạy đến dòng if


