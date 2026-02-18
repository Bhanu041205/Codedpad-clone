package com.example.myapp.controller;

import com.example.myapp.model.Pad;
import com.example.myapp.model.PadCreateRequest;
import com.example.myapp.model.PadResponse;
import com.example.myapp.model.RunCodeRequest;
import com.example.myapp.model.RunCodeResponse;
import com.example.myapp.service.PadService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class PadApiController {
	private final PadService padService;

	public PadApiController(PadService padService) {
		this.padService = padService;
	}

	@PostMapping("/pads")
	public PadResponse createPad(@RequestBody PadCreateRequest request) {
		Pad pad = padService.createPad(request.getTitle(), request.getLanguage(), request.getContent());
		return new PadResponse(pad);
	}

	@GetMapping("/pads/{id}")
	public PadResponse getPad(@PathVariable String id) {
		Pad pad = padService.getPad(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		return new PadResponse(pad);
	}

	@GetMapping("/pads")
	public List<PadResponse> listPads() {
		return padService.listPads().stream().map(PadResponse::new).toList();
	}

	@PostMapping("/execute")
	public RunCodeResponse execute(@RequestBody RunCodeRequest request) {
		RunCodeResponse response = new RunCodeResponse();
		response.setStatus("disabled");
		response.setStdout("Execution is disabled in this demo.");
		response.setStderr("");
		return response;
	}
}
