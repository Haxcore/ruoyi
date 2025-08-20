package org.dromara.test;

import cn.hutool.core.bean.BeanUtil;
import com.supcon.OtsApplication;
import com.supcon.ots.archive.domain.ProjectArchiveMaterial;
import com.supcon.ots.archive.mapper.ProjectArchiveMaterialMapper;
import com.supcon.ots.develop.domain.ProjectBasicInfo;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.deepoove.poi.XWPFTemplate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest(classes = OtsApplication.class)
public class FillWorldTest {

    @Autowired
    private ProjectBasicInfoMapper projectBasicInfoMapper;

    @Autowired
    private ProjectArchiveMaterialMapper projectArchiveMaterialMapper;

    @Test
    public void testFillWorld() throws IOException {
        ProjectBasicInfo projectBasicInfo = projectBasicInfoMapper.selectById(1844279994396618754L);
        InputStream resourceAsStream = ClassLoader.getSystemClassLoader().getResourceAsStream("templates/培训需求分析及实施计划.docx");
        XWPFTemplate template = XWPFTemplate.compile(resourceAsStream);  // 读取模板内容
        template.render(BeanUtil.beanToMap(projectBasicInfo));
        template.writeAndClose(Files.newOutputStream(Paths.get("C:\\Users\\3362\\Desktop\\归档\\空白文件\\培训需求分析及实施计划.docx")));
    }

    @Test
    public void generate() {
        List<ProjectArchiveMaterial> projectArchiveMaterials = projectArchiveMaterialMapper.selectList();
        projectArchiveMaterials.forEach(e -> e.setArchivesId(null));
        List<ProjectArchiveMaterial> result = new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            ProjectArchiveMaterial projectArchiveMaterial = BeanUtil.copyProperties(projectArchiveMaterials.get(0), ProjectArchiveMaterial.class);
            result.add(projectArchiveMaterial);
        }
        projectArchiveMaterialMapper.insertBatch(result);
    }
}
