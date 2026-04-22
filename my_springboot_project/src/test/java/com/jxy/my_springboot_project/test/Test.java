package com.jxy.my_springboot_project.test;

import com.jxy.my_springboot_project.SPI.Search;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.ServiceLoader;

import static java.time.LocalDate.now;
import static java.time.temporal.TemporalAdjusters.lastDayOfMonth;


/**
 * @author jxy
 * @date 2021/9/13
 * @Description
 */
public class Test {

    public static void main(String[] args) {
        LocalDate now = now(Clock.systemDefaultZone());
        System.out.println(11);
        int year = now.getYear();
        DayOfWeek dayOfWeek = now.getDayOfWeek();
        LocalDate of = LocalDate.of(2018, 10, 20);
        System.out.println(of);
        LocalDate plus = of.plusWeeks(1).plus(3, ChronoUnit.DAYS);
        System.out.println(plus);
        LocalDate with = plus.with(lastDayOfMonth());
        System.out.println(with);
        LocalDateTime nowTime = LocalDateTime.now();
        LocalDateTime localDateTime = nowTime.truncatedTo(ChronoUnit.MINUTES);
        System.out.println(localDateTime);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String format = now.format(dateTimeFormatter);
        System.out.println(format);
        DateTimeFormatter dateTimeFormatter2 = DateTimeFormatter.ofPattern("HH:mm:ss");
        String format2 = nowTime.format(dateTimeFormatter2);
        System.out.println(format2);

        ServiceLoader<Search> load = ServiceLoader.load(Search.class);
        Iterator<Search> iterator = load.iterator();
        while (iterator.hasNext()){
            Search next = iterator.next();
            next.searchDoc("eaa");
        }

        int a = 0;
        while (a < 5){
            switch (a){
                case 0:;
                case 3:
                    a=a+2;
                case 1:
                    a=a+4;
                case 2:
                    a=a+3;
                break;
                default:
                    a=a+7;
            }
        }
        System.out.printf(String.valueOf(a));
    }
}
























































































