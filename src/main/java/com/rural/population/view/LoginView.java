// LoginView.java
package com.rural.population.view;

import com.rural.population.entity.Operator;
import com.rural.population.service.OperatorService;
import com.rural.population.util.ValidationUtil;
import java.util.Scanner;

public class LoginView {
    private Scanner scanner = new Scanner(System.in);
    private OperatorService operatorService = new OperatorService();

    public void showLogin() {
        while (true) {
            System.out.println("\n========== 登录 ==========");
            System.out.print("用户名: ");
            String username = scanner.nextLine();

            System.out.print("密码: ");
            String password = scanner.nextLine();


            if (!ValidationUtil.isNotEmpty(username) || !ValidationUtil.isNotEmpty(password)) {
                System.out.println("错误：用户名和密码不能为空！");
                continue;
            }

            Operator operator = operatorService.validateLogin(username, password);

            if (operator != null) {
                System.out.println("登录成功！欢迎，" + username + "！");

                // 根据用户角色显示不同界面
                if (operator.isAdmin()) {
                    AdminView adminView = new AdminView();
                    adminView.showAdminMenu();
                } else {
                    OperatorView operatorView = new OperatorView(operator.getId());
                    operatorView.showOperatorMenu();
                }
            } else {
                System.out.println("登录失败！用户名或密码错误。");

                System.out.print("是否重试？(y/n): ");
                String retry = scanner.nextLine();
                if (!"y".equalsIgnoreCase(retry)) {
                    System.out.println("感谢使用，再见！");
                    break;
                }
            }
        }
    }
}