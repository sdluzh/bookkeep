package com.luzh.bookkeep.javabean;

import com.luzh.bookkeep.entity.BillClassTypeEntity;

import java.util.List;

public class ClassTypeBean {


    private String classTypeName;

    private List<BillClassTypeEntity> billClassTypeEntity;

    public ClassTypeBean(String classTypeName, List<BillClassTypeEntity> billClassTypeEntity) {
        this.classTypeName = classTypeName;
        this.billClassTypeEntity = billClassTypeEntity;
    }

    public String getClassTypeName() {
        return classTypeName;
    }

    public void setClassTypeName(String classTypeName) {
        this.classTypeName = classTypeName;
    }

    public List<BillClassTypeEntity> getBillClassTypeEntity() {
        return billClassTypeEntity;
    }

    public void setBillClassTypeEntity(List<BillClassTypeEntity> billClassTypeEntity) {
        this.billClassTypeEntity = billClassTypeEntity;
    }
}
