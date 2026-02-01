package com.project.data.exporter.mapper;

import com.project.data.exporter.db_model.Customer;
import com.project.data.exporter.db_model.Order;
import com.project.data.exporter.endpoints.protocol.CustomerDto;
import com.project.data.exporter.endpoints.protocol.OrderDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface DataMapper {

    DataMapper INSTANCE = Mappers.getMapper(DataMapper.class);

    @Mapping(target = "orders", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modificationDate", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    Customer map(CustomerDto request);

    CustomerDto map(Customer entity);

    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modificationDate", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    Order map(OrderDto request);

    @Mapping(target = "customerId", source = "customer.id")
    OrderDto map(Order entity);
}