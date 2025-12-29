package sptech.school.store.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PagedResponseDTO<T> {
    private List<T> items;
    private int page;
    private int size;
    private long total;
}
