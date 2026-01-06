package com.sbms.main;

import com.sbms.util.DBUtil;
import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        try (Connection con = DBUtil.getConnection()) {
            System.out.println("Database connected successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
