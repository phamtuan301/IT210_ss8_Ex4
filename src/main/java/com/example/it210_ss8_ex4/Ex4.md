Input:
username, password, confirmPassword
Output:
Hợp lệ -> tạo tài khoản 
Không hợp lệ -> trả lỗi “password không khớp
 

Giải pháp 1:Xử lý thủ công bên trong Controller hoặc Service (sử dụng if-else).
Vấn đề:
- Dễ NPE
- Lặp lại nhiều nơi
- Vi phạm Separation of Concerns
  Giải pháp 2: Viết một Custom Validation áp dụng ở Cấp độ Class (Class-Level Annotation) gắn lên trên đầu class DTO.
- Logic nằm trong Validator → sạch, reusable


| Tiêu chí      | if-else Controller  | Custom Validator |
| ------------- |---------------------| ----------- |
| Boilerplate   | nhiều               |  ít         |
| Tái sử dụng   | không               |  cao        |
| Clean Code    | vi phạm             |  đúng       |
| Dễ test       | khó                 |  dễ         |
| Scale project | kém                 |  tốt        |

Chọn: Custom Class-Level Annotation