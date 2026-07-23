package com.xjx.personmis.repository;

import com.xjx.personmis.entity.Quit;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuitRepository {
    int addQuit(Quit quit);
    List<Quit> selectQuitStaff(Quit quit);
    List<Quit> selectQuitsByCon(Quit quit);
}
