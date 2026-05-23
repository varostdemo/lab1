/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1;

import com.mycompany.lab1.entity.MissionEntity;
import com.mycompany.lab1.model.Mission;
import com.mycompany.lab1.parsers.MissionParser;
import com.mycompany.lab1.parsers.ParserFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.List;
/**
 *
 * @author admin
 */
@RestController
@RequestMapping("/api/missions")
public class MissionApiController {

    @Autowired
    private MissionService missionService;

    @Autowired
    private MissionRepository missionRepository;

    @PostMapping("/upload")
    public String uploadMission(@RequestParam("file") MultipartFile file) {
        try {
            File tempFile = File.createTempFile("upload-", file.getOriginalFilename());
            file.transferTo(tempFile);

            MissionParser parser = ParserFactory.getInstance().getParser(tempFile);
            if (parser == null) {
                return "Ошибка: неподдерживаемый формат файла";
            }

            Mission missionModel = parser.parse(tempFile);
            missionService.saveMission(missionModel);

            tempFile.delete();
            return "Миссия успешно загружена! ID: " + missionModel.getMissionId();

        } catch (Exception e) {
            return "Ошибка загрузки: " + e.getMessage();
        }
    }

    @GetMapping
    public List<MissionEntity> getAllMissions() {
        return missionRepository.findAll();
    }

    @GetMapping("/{id}")
    public MissionEntity getMissionById(@PathVariable Long id) {
        return missionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Миссия не найдена"));
    }

    @GetMapping("/{id}/report")
    public String getReport(@PathVariable Long id) {
        return missionService.buildReport(id);
    }
}
