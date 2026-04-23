// RegionDao.java
package com.rural.population.dao;

import com.rural.population.entity.Region;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegionDao extends BaseDao {

    // 增加地区
    public boolean addRegion(Region region) throws SQLException {
        String sql = "INSERT INTO region (region_code, region_name, region_type, parent_id) VALUES (?, ?, ?, ?)";
        return executeUpdate(sql, region.getRegionCode(), region.getRegionName(),
                region.getRegionType(), region.getParentId()) > 0;
    }

    // 删除地区
    public boolean deleteRegion(int id) throws SQLException {
        // 检查是否有下级地区
        String checkSql = "SELECT COUNT(*) FROM region WHERE parent_id = ?";
        try (ResultSet rs = executeQuery(checkSql, id)) {
            if (rs.next() && rs.getInt(1) > 0) {
                throw new SQLException("该地区存在下级地区，请先删除下级地区");
            }
        }

        // 检查是否有操作员或户头使用此地区
        checkSql = "SELECT COUNT(*) FROM operator WHERE work_region_id = ?";
        try (ResultSet rs = executeQuery(checkSql, id)) {
            if (rs.next() && rs.getInt(1) > 0) {
                throw new SQLException("有操作员使用此地区，无法删除");
            }
        }

        checkSql = "SELECT COUNT(*) FROM household WHERE region_id = ?";
        try (ResultSet rs = executeQuery(checkSql, id)) {
            if (rs.next() && rs.getInt(1) > 0) {
                throw new SQLException("有户头使用此地区，无法删除");
            }
        }

        String sql = "DELETE FROM region WHERE id = ?";
        return executeUpdate(sql, id) > 0;
    }

    // 修改地区
    public boolean updateRegion(Region region) throws SQLException {
        String sql = "UPDATE region SET region_name = ?, region_code = ? WHERE id = ?";
        return executeUpdate(sql, region.getRegionName(), region.getRegionCode(), region.getId()) > 0;
    }

    // 查询所有地区
    public List<Region> getAllRegions() throws SQLException {
        List<Region> list = new ArrayList<>();
        String sql = "SELECT * FROM region ORDER BY region_type, parent_id, region_code";

        try (ResultSet rs = executeQuery(sql)) {
            while (rs.next()) {
                list.add(extractRegionFromResultSet(rs));
            }
        }
        return list;
    }

    // 根据ID查询地区
    public Region getRegionById(int id) throws SQLException {
        String sql = "SELECT * FROM region WHERE id = ?";

        try (ResultSet rs = executeQuery(sql, id)) {
            if (rs.next()) {
                return extractRegionFromResultSet(rs);
            }
        }
        return null;
    }

    // 根据父ID查询子地区
    public List<Region> getRegionsByParentId(Integer parentId) throws SQLException {
        List<Region> list = new ArrayList<>();
        String sql;

        if (parentId == null) {
            sql = "SELECT * FROM region WHERE parent_id IS NULL ORDER BY region_code";
            try (ResultSet rs = executeQuery(sql)) {
                while (rs.next()) {
                    list.add(extractRegionFromResultSet(rs));
                }
            }
        } else {
            sql = "SELECT * FROM region WHERE parent_id = ? ORDER BY region_code";
            try (ResultSet rs = executeQuery(sql, parentId)) {
                while (rs.next()) {
                    list.add(extractRegionFromResultSet(rs));
                }
            }
        }
        return list;
    }

    // 根据类型查询地区
    public List<Region> getRegionsByType(int type) throws SQLException {
        List<Region> list = new ArrayList<>();
        String sql = "SELECT * FROM region WHERE region_type = ? ORDER BY region_code";

        try (ResultSet rs = executeQuery(sql, type)) {
            while (rs.next()) {
                list.add(extractRegionFromResultSet(rs));
            }
        }
        return list;
    }

    // 获取地区树状结构
    public List<Region> getRegionTree() throws SQLException {
        List<Region> provinces = getRegionsByType(1); // 获取所有省份

        for (Region province : provinces) {
            List<Region> cities = getRegionsByParentId(province.getId());
            province.setChildren(cities);

            for (Region city : cities) {
                List<Region> counties = getRegionsByParentId(city.getId());
                city.setChildren(counties);

                for (Region county : counties) {
                    List<Region> towns = getRegionsByParentId(county.getId());
                    county.setChildren(towns);

                    for (Region town : towns) {
                        List<Region> villages = getRegionsByParentId(town.getId());
                        town.setChildren(villages);
                    }
                }
            }
        }

        return provinces;
    }

    // 从结果集提取地区对象
    private Region extractRegionFromResultSet(ResultSet rs) throws SQLException {
        Region region = new Region();
        region.setId(rs.getInt("id"));
        region.setRegionCode(rs.getString("region_code"));
        region.setRegionName(rs.getString("region_name"));
        region.setRegionType(rs.getInt("region_type"));
        region.setParentId(rs.getInt("parent_id"));
        if (rs.wasNull()) {
            region.setParentId(null);
        }
        region.setCreatedTime(rs.getTimestamp("created_time"));
        return region;
    }

    // 检查地区编码是否存在
    public boolean existsRegionCode(String regionCode) throws SQLException {
        return exists("region", "region_code", regionCode);
    }

    // 获取地区数量
    public int getRegionCount() throws SQLException {
        return getTotalCount("region");
    }
}