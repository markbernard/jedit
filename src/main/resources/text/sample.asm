section .data
    msg db "Hello, World!", 10   ; String with newline character (ASCII 10)
    len equ $ - msg              ; Calculate length of the string

section .text
    global _start

_start:
    ; sys_write(stdout, msg, len)
    mov rax, 1                   ; Syscall number 1 (sys_write)
    mov rdi, 1                   ; File descriptor 1 (stdout)
    mov rsi, msg                 ; Pointer to message
    mov rdx, len                 ; Message length
    syscall                      ; Invoke kernel

    ; sys_exit(0)
    mov rax, 60                  ; Syscall number 60 (sys_exit)
    xor rdi, rdi                 ; Return status 0 (faster than mov rdi, 0)
    syscall                      ; Invoke kernel
