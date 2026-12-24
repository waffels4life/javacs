package com.javacs.hardware;

public class Permissions {

    static final int READ   = 1 << 0;
    static final int WRITE  = 1 << 1;
    static final int DELETE = 1 << 2;
    static final int UPDATE = 1 << 3;
    static final int ADMIN  = 1 << 4;

    public static void main(String[] args) {

        int permissions = 0;

        // Grant permissions
        permissions |= READ;
        permissions |= WRITE;
        permissions |= DELETE;

        // Check permission
        boolean canRead = (permissions & READ) != 0;

        // Revoke permission
        permissions &= ~DELETE;

        System.out.println(canRead);
    }
}
