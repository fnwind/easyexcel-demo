package fn.demo.excel.demo;

import cn.hutool.core.util.RandomUtil;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author chenshoufeng
 * @since 2026/2/10 下午3:57
 **/
@Data
public class ExcelData {
    @ExcelIgnore
    private Long id;

    @ExcelProperty("${excel.username:用户名}")
    private String username;

    @ExcelIgnore
    private String password;

    @ExcelProperty("${excel.nickname:昵称}")
    private String nickname;

    public static List<ExcelData> createTestData() {
        List<ExcelData> dataList = new ArrayList<>();
        for (long i = 1; i <= 10; i++) {
            ExcelData data = new ExcelData();
            data.setId(i);
            data.setUsername(RandomUtil.randomString(10));
            data.setPassword(RandomUtil.randomString(8));
            data.setNickname(RandomUtil.randomString(8));
            dataList.add(data);
        }
        return dataList;
    }
}
