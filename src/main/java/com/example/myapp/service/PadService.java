package com.example.myapp.service;

import com.example.myapp.model.Pad;
import com.example.myapp.repo.PadRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PadService {
	private final PadRepository padRepository;

	public PadService(PadRepository padRepository) {
		this.padRepository = padRepository;
	}

	public Pad createPad(String title, String language, String content) {
		Pad pad = new Pad();
		pad.setTitle(title);
		pad.setLanguage(language);
		pad.setContent(content);
		return padRepository.save(pad);
	}

	public Optional<Pad> getPad(String id) {
		return padRepository.findById(id);
	}

	public List<Pad> listPads() {
		return padRepository.findAll(Sort.by(Sort.Direction.DESC, "updatedAt"));
	}

	public Optional<Pad> updatePadContent(String id, String title, String language, String content) {
		return padRepository.findById(id).map(pad -> {
			if (title != null) {
				pad.setTitle(title);
			}
			if (language != null) {
				pad.setLanguage(language);
			}
			if (content != null) {
				pad.setContent(content);
			}
			return padRepository.save(pad);
		});
	}
}
