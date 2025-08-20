package org.dromara.test;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.supcon.OtsApplication;
import com.supcon.common.mail.utils.MailUtils;
import com.supcon.ots.develop.domain.vo.ImplementProjectDetailVo;
import com.supcon.ots.develop.domain.vo.StudentInfoVo;
import com.supcon.ots.develop.mapper.ProjectBasicInfoMapper;
import com.supcon.system.domain.SysDictData;
import com.supcon.system.domain.vo.SysDictDataVo;
import com.supcon.system.mapper.SysDictDataMapper;
import com.supcon.system.mapper.SysUserMapper;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;

import java.io.IOException;
import java.io.StringWriter;
import java.util.*;

@SpringBootTest(classes = OtsApplication.class)
public class MailTest {

    @Autowired
    private ProjectBasicInfoMapper projectBasicInfoMapper;

    @Autowired
    private SysDictDataMapper sysDictDataMapper;

    @Autowired
    private SysUserMapper sysUserMapper;




    @Test
    public void testSendMail() throws IOException, TemplateException {
        Configuration configuration = new Configuration(Configuration.VERSION_2_3_33);
        configuration.setDefaultEncoding("UTF-8");
        configuration.setClassLoaderForTemplateLoading(this.getClass().getClassLoader(), "templates");
        Template template = configuration.getTemplate("项目实施通知.ftl");
        Map<String, Object> data = new HashMap<>();
        data.put("projectName", "化工原理");
        StringWriter stringWriter = new StringWriter();
        template.process(data, stringWriter);
        System.out.println(stringWriter);
        MailUtils.send("zhang.weidong@supcon.net.cn", "fei.jiaqi@supcon.net.cn","", "项目实施通知", stringWriter.toString(), true);
    }

    @Test
    public void testSendMail2() {
        List<String> to = Arrays.asList("zhang.weidong@supcon.net.cn","fei.jiaqi@supcon.net.cn");
        String subject = "OTS测试邮件";
        String text = "职业卫生培训班于2024年5月15日13:00-17:00开课，上课安排情况如下：<br/>\n" +
            "拜托通知相关人员准时参训，带好笔记本和笔，感谢\n" +
            "    <table border=\"1\" cellspacing=\"0\" cellpadding=\"0\">\n" +
            "        <tr>\n" +
            "            <th>日期</th>\n" +
            "            <th>星期</th>\n" +
            "            <th>培训项目</th>\n" +
            "            <th>培训时间</th>\n" +
            "        </tr>\n" +
            "        <tr>\n" +
            "            <td>5月15日</td>\n" +
            "            <td>星期三</td>\n" +
            "            <td>职业卫生培训</td>\n" +
            "            <td>13:00-17:00</td>\n" +
            "        </tr>\n" +
            "    </table>";
        MailUtils.send(String.join(",", to), "","", subject, text, true);
    }


    @Test
    public void testMail3() {
        ImplementProjectDetailVo vo = projectBasicInfoMapper.selectImplementProjectInfoVoById(1843556003246903297L);

        SysDictDataVo teachLocation = sysDictDataMapper.selectVoOne(
            Wrappers.<SysDictData>lambdaQuery()
                .eq(SysDictData::getDictType, "ots_teaching_position")
                .eq(SysDictData::getDictValue, vo.getTeachingLocation())
        );

//        CourseOverviewVo courseOverviewVo = courseOverviewMapper.selectDetailVoById(courseId);

        //获取学员的id列表
        List<StudentInfoVo> students = getStudentInfoVos(vo.getEntryUser());


        Date beginTime = vo.getBeginTime();
        Date endTime = vo.getEndTime();
        Map<String, Object> data = new HashMap<>();

        data.put("projectName", vo.getProjectName());
        data.put("datetime", DateUtil.format(beginTime, "yyyy年mm月dd日 hh:mm~") + DateUtil.format(endTime, "hh:mm"));
        data.put("date", DateUtil.format(beginTime, "mm月dd日"));
        data.put("week", DateUtil.dayOfWeekEnum(beginTime).toChinese());
        data.put("time", DateUtil.format(beginTime, "hh:mm~") + DateUtil.format(endTime, "hh:mm"));
        data.put("teachObject", vo.getTeachObject());
        data.put("teachLocation", teachLocation.getDictLabel());
        data.put("projectLeaderName", vo.getProjectLeaderName());
        data.put("teacherNames", "费佳棋");
        data.put("students", students);

        Configuration configuration = new Configuration(Configuration.VERSION_2_3_33);
        configuration.setDefaultEncoding("UTF-8");
        configuration.setClassLoaderForTemplateLoading(this.getClass().getClassLoader(), "templates");
        Template template = null;
        String emailHtml = null;
        try {
            template = configuration.getTemplate("项目实施通知.ftl");
//            template.process(data, stringWriter);
            emailHtml = FreeMarkerTemplateUtils.processTemplateIntoString(template, data);
            System.out.println(emailHtml);
        } catch (IOException | TemplateException e) {
            throw new RuntimeException(e);
        }

        MailUtils.send("zhang.weidong@supcon.net.cn", "fei.jiaqi@supcon.net.cn","", "项目实施通知", emailHtml, true);
    }


    private List<StudentInfoVo> getStudentInfoVos(String entryUser) {
        //获取学员的id
        List<Long> userIds = Arrays.stream(entryUser.split(",")).map(Long::parseLong).toList();

        //查询学员基础信息
        List<StudentInfoVo> studentInfoVos = new ArrayList<>(userIds.size());

        if (CollUtil.isNotEmpty(userIds)) {
            studentInfoVos = projectBasicInfoMapper.selectStudentsInfo(userIds);
        }
        return studentInfoVos;
    }
}
