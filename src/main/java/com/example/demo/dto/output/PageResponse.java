package com.example.demo.dto.output;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageResponse {
    List<Object> content;
    int page;             // หน้าเริ่ม 0
    int size;             // จำนวนต่อหน้า
    long totalElements;   // จำนวนทั้งหมด
    int totalPages;       // จำนวนหน้า
    boolean first;
    boolean last;
    String sort;
}
