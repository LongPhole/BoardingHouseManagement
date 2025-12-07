package com.bhm.common.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Data
@SuperBuilder
@NoArgsConstructor
public class BaseSearchDTO implements Serializable {
    private Integer pageIndex = 0;
    private Integer pageSize = 10;
    private String keyword;
    private String sortBy;
    private String sortDirection; // ASC or DESC
}

