package top.qiguaideaaaa.log.utils;

import top.qiguaideaaaa.log.cell.LogCell;

public interface LogCellConverter<T extends LogCell> {
    T getNewLogCell(LogCell otherLogCell);
}
