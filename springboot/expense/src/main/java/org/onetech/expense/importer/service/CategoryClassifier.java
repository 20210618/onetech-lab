package org.onetech.expense.importer.service;

import org.onetech.expense.common.Categories;
import org.onetech.expense.common.Texts;

import java.util.List;
import java.util.regex.Pattern;

/**
 * 分类归一与商户关键词猜测，规则与前端一致。
 */
public final class CategoryClassifier {

    private record Rule(String name, Pattern pattern) {
        Rule(String name, String regex) {
            this(name, Pattern.compile(regex));
        }
    }

    private static final List<Rule> CAT_RULES = List.of(
            new Rule("餐饮", "餐|美食|食品|咖啡|茶|酒|外卖|生鲜|水果|零食|饮料|烘焙|面|饭"),
            new Rule("交通", "交通|出行|打车|出租|地铁|公交|单车|加油|停车|高速|火车|机票|航空"),
            new Rule("购物", "购物|服饰|装扮|数码|家电|日用|百货|超市|美妆|护肤|母婴|宠物|家居"),
            new Rule("居住", "住房|居住|房租|物业|水电|燃气|通讯|话费|宽带|还款|贷款|利息"),
            new Rule("娱乐", "娱乐|文化|电影|游戏|演出|运动|健身|旅游|旅行|酒店|景点|门票|书"),
            new Rule("医疗", "医疗|健康|药|医院|体检|牙科|门诊"),
            new Rule("订阅", "订阅|会员|数字|软件|云|存储|音乐|视频")
    );

    private static final List<Rule> GUESS_RULES = List.of(
            new Rule("餐饮", "美团|饿了么|外卖|咖啡|瑞幸|星巴克|喜茶|奶茶|食堂|餐厅|饭店|火锅|烧烤|拉面|包子|豆浆|便利店|全家|罗森|7-?11|肯德基|麦当劳|必胜客|海底捞|老乡鸡|轻食|沙拉|水果|生鲜|盒马|菜市场|烘焙|面包|酒"),
            new Rule("交通", "地铁|公交|滴滴|出行|打车|出租|单车|哈啰|青桔|加油|中石化|中石油|停车|高速|火车|12306|航空|机票|车费"),
            new Rule("购物", "淘宝|天猫|京东|拼多多|超市|山姆|屈臣氏|宜家|无印|优衣库|服饰|数码|Apple|苹果|小米|华为|戴森|商城|百货|旗舰店|自营"),
            new Rule("居住", "房租|租金|物业|电费|水费|燃气|煤气|话费|宽带|移动|联通|电信|充值"),
            new Rule("娱乐", "电影|影城|猫眼|淘票票|游戏|Steam|健身|游泳|球馆|演出|门票|KTV|桌游|展览|旅游|酒店"),
            new Rule("医疗", "医院|药房|药店|大参林|益丰|同仁堂|体检|口腔|诊所|门诊"),
            new Rule("订阅", "会员|订阅|iCloud|云盘|网盘|音乐|视频|Netflix|Spotify|效率|软件")
    );

    private CategoryClassifier() {
    }

    public static String mapCategory(String raw) {
        String s = Texts.clean(raw, 30);
        if (s.isEmpty()) {
            return "";
        }
        if (Categories.isValid(s)) {
            return s;
        }
        for (Rule rule : CAT_RULES) {
            if (rule.pattern().matcher(s).find()) {
                return rule.name();
            }
        }
        return Categories.OTHER;
    }

    public static String guessCategory(String text) {
        if (text == null) {
            return Categories.OTHER;
        }
        for (Rule rule : GUESS_RULES) {
            if (rule.pattern().matcher(text).find()) {
                return rule.name();
            }
        }
        return Categories.OTHER;
    }
}
