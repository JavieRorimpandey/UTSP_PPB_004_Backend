package com.example.finditapi;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/laporan")
@CrossOrigin(origins = "*")
public class LaporanController {

    private final List<Laporan> laporanList = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    @GetMapping
    public List<Laporan> getAllLaporan() {
        return laporanList;
    }

    @GetMapping("/{id}")
    public Laporan getLaporanById(@PathVariable Long id) {

        for (Laporan laporan : laporanList) {
            if (laporan.getId().equals(id)) {
                return laporan;
            }
        }

        return null;
    }

    @PostMapping
    public Laporan tambahLaporan(@RequestBody Laporan laporan) {

        laporan.setId(counter.incrementAndGet());

        laporanList.add(laporan);

        return laporan;
    }

    @DeleteMapping("/{id}")
    public String deleteLaporan(@PathVariable Long id) {

        laporanList.removeIf(item -> item.getId().equals(id));

        return "Laporan berhasil dihapus";
    }
}