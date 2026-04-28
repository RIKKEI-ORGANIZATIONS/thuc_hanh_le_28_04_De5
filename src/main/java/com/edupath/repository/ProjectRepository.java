package com.edupath.repository;

import com.edupath.model.Project;

import java.util.ArrayList;
import java.util.List;

public class ProjectRepository {
    private static  final List<Project> list=new ArrayList<>();
    private static long idCounter=1;
    static {
        list.add(new Project(idCounter++, "Website bán laptop", "FPT",
                java.time.LocalDate.of(2026, 4, 1),
                java.time.LocalDate.of(2026, 6, 1),
                50000000, "Đang thực hiện"));

        list.add(new Project(idCounter++, "App quản lý nhà hàng", "Viettel",
                java.time.LocalDate.of(2026, 3, 1),
                java.time.LocalDate.of(2026, 5, 1),
                80000000, "Mới"));

        list.add(new Project(idCounter++, "Hệ thống AI gợi ý", "VNPT",
                java.time.LocalDate.of(2026, 2, 1),
                java.time.LocalDate.of(2026, 7, 1),
                120000000, "Hoàn thành"));
    }
    public  static List<Project> getAll(){
        return list;
    }
    public static void add(Project p){
        p.setId(idCounter++);
        list.add(p);
    }
    public static void update(Project p){
        for (int i=0;i< list.size();i++){
            if (list.get(i).getId().equals(p.getId())){
                list.set(i,p);
                return;
            }
        }
    }
    public static Project findById(Long id){
        return list.stream().filter(p->p.getId().equals(id)).findFirst().orElse(null);
    }
    public static void delete(Long id){
        list.removeIf(p->p.getId().equals(id));
    }
}
