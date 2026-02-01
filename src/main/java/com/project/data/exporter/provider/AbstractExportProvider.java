package com.project.data.exporter.provider;

import com.project.data.exporter.endpoints.protocol.ExportRequest;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

abstract class AbstractExportProvider implements ExportDataProvider {

    protected abstract NamedParameterJdbcTemplate getJdbcTemplate();

    @Override
    public List<Map<String, Object>> fetchData(ExportRequest request, int page, int pageSize) {
        var projection = request.getProjection();
        var selectClause = CollectionUtils.isEmpty(projection) ? "*" : String.join(", ", projection);

        var orderByClause = buildOrderBy(request.getSortBy(), request.getSortDirection());

        var sql = String.format("SELECT %s FROM %s ORDER BY %s LIMIT :limit OFFSET :offset",
                selectClause, getSource().getTableName(), orderByClause);

        var params = Map.of(
                "limit", pageSize,
                "offset", (page - 1) * pageSize);

        return getJdbcTemplate().queryForList(sql, params);
    }

    @Override
    public long countData() {
        var count = getJdbcTemplate().getJdbcOperations()
                .queryForObject("SELECT count(*) FROM " + getSource().getTableName(), Long.class);

        return count != null ? count : 0L;
    }


    private String buildOrderBy(String sortBy, String sortDirection) {
        if (sortBy == null || sortDirection == null) {
            return "id ASC";
        }

        var column = sortBy.replaceAll("[^a-zA-Z0-6_]", "");
        return column + " " + sortDirection;
    }
}