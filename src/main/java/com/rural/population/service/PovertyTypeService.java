// PovertyTypeService.java
package com.rural.population.service;

import com.rural.population.dao.PovertyTypeDao;
import com.rural.population.entity.PovertyType;
import com.rural.population.util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class PovertyTypeService {
    private PovertyTypeDao povertyTypeDao = new PovertyTypeDao();
    private Scanner scanner = new Scanner(System.in);

    // 增加贫困种类
    public void addPovertyType() {
        System.out.println("\n=== 增加贫困种类 ===");

        try {
            System.out.print("贫困种类名称: ");
            String typeName = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(typeName)) {
                System.out.println("错误：贫困种类名称不能为空！");
                return;
            }

            // 检查是否已存在
            if (povertyTypeDao.getPovertyTypeByName(typeName) != null) {
                System.out.println("错误：该贫困种类已存在！");
                return;
            }

            System.out.print("描述: ");
            String description = scanner.nextLine();

            System.out.print("确认添加吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                PovertyType povertyType = new PovertyType(typeName, description);

                if (povertyTypeDao.addPovertyType(povertyType)) {
                    System.out.println("贫困种类添加成功！");
                } else {
                    System.out.println("贫困种类添加失败！");
                }
            } else {
                System.out.println("已取消添加操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 删除贫困种类
    public void deletePovertyType() {
        System.out.println("\n=== 删除贫困种类 ===");
        showAllPovertyTypes();

        try {
            System.out.print("请输入要删除的贫困种类ID: ");
            String idStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(idStr)) {
                System.out.println("错误：ID不能为空！");
                return;
            }

            int id;
            try {
                id = Integer.parseInt(idStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的数字ID！");
                return;
            }

            System.out.print("确认删除吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (povertyTypeDao.deletePovertyType(id)) {
                    System.out.println("贫困种类删除成功！");
                } else {
                    System.out.println("贫困种类删除失败！");
                }
            } else {
                System.out.println("已取消删除操作。");
            }
        } catch (SQLException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    // 显示所有贫困种类
    public List<PovertyType> showAllPovertyTypes() {
        System.out.println("\n=== 所有贫困种类 ===");

        try {
            List<PovertyType> list = povertyTypeDao.getAllPovertyTypes();

            if (list.isEmpty()) {
                System.out.println("暂无贫困种类数据。");
                return list;
            }

            System.out.println("ID\t名称\t\t描述\t\t创建时间");
            System.out.println("----------------------------------------------------------------");
            for (PovertyType pt : list) {
                String description = pt.getDescription();
                if (description != null && description.length() > 15) {
                    description = description.substring(0, 15) + "...";
                }

                System.out.printf("%d\t%s\t\t%s\t\t%s\n",
                        pt.getId(), pt.getTypeName(),
                        description != null ? description : "无",
                        pt.getCreatedTime());
            }

            System.out.println("总计: " + list.size() + " 种贫困类型");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
        return null;
    }

    public List<PovertyType> getAllPovertyTypes() throws SQLException {
        return povertyTypeDao.getAllPovertyTypes(); // 新增DAO方法，返回所有类型列表
    }

    // 修改贫困种类
    public void updatePovertyType() {
        System.out.println("\n=== 修改贫困种类 ===");
        showAllPovertyTypes();

        try {
            System.out.print("请输入要修改的贫困种类ID: ");
            String idStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(idStr)) {
                System.out.println("错误：ID不能为空！");
                return;
            }

            int id;
            try {
                id = Integer.parseInt(idStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的数字ID！");
                return;
            }

            PovertyType povertyType = povertyTypeDao.getPovertyTypeById(id);
            if (povertyType == null) {
                System.out.println("错误：未找到该贫困种类！");
                return;
            }

            System.out.println("当前信息:");
            System.out.println("名称: " + povertyType.getTypeName());
            System.out.println("描述: " + povertyType.getDescription());

            System.out.println("\n请输入新信息（直接回车保持原值）:");

            System.out.print("名称[" + povertyType.getTypeName() + "]: ");
            String typeName = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(typeName)) {
                povertyType.setTypeName(typeName);
            }

            System.out.print("描述[" + (povertyType.getDescription() != null ? povertyType.getDescription() : "") + "]: ");
            String description = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(description)) {
                povertyType.setDescription(description);
            }

            System.out.print("确认修改吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (povertyTypeDao.updatePovertyType(povertyType)) {
                    System.out.println("贫困种类修改成功！");
                } else {
                    System.out.println("贫困种类修改失败！");
                }
            } else {
                System.out.println("已取消修改操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 获取贫困种类列表（供其他Service使用）
    public List<PovertyType> getPovertyTypeList() throws SQLException {
        return povertyTypeDao.getAllPovertyTypes();
    }

    public PovertyType getPovertyTypeById(int id) {
        try {
            return povertyTypeDao.getPovertyTypeById(id);
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
            return null;
        }
    }

    public boolean deletePovertyType(int id) {
            return false;
    }

    public boolean updatePovertyType(PovertyType pt) {
            return false;
    }

    public boolean addPovertyType(PovertyType pt) {
            return false;
    }
}