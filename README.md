### **HttpBasicFilter** extends OncePerRequestFilter

вытащить данные связанные с аутентификацией (именно для basic), сформировать запрос аутентификации, передавать этот запрос AuthenticationManager

---

### interface **AuthenticationManager**
принять запрос на аутентификацию и отдать ответ аутентификации.

---


### **Authentication**
контейнер для данных связанных с аутентификацией (запрос ответ)

### **UsernamePasswordAuthenticationToken**
конкретный токен аутентификации с логином и паролем

---

### interface **AuthenticationProvider**
некоторый провайдер аутентификации, который умеет (если) аутентифицировать пользователя конкретным способом,

### **DaoAuthenticationProvider**
конкретный провайдер, которые умеет аутентифицировать на основе логина и пароля

---

### **ProviderManager** implements AutheticationManager
менеджер аутентификации, который маршрутизирует Authentication запрос на подходящий провайдер

---

### **Нужно для реализицаии кастомной аутентификации**
Filter

Authentication

AuthenticationProvider
