package com.demoproject.journalApp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demoproject.journalApp.entity.JournalEntry;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

	private Map<Long, JournalEntry> journalentries = new HashMap<>();
	
	@GetMapping
	public List<JournalEntry> getAll() {
		return new ArrayList<>(journalentries.values());

	}
	
	@PostMapping
	public String createEntry(@RequestBody JournalEntry myEntry) {
	    journalentries.put(myEntry.getId(), myEntry);
	    return "Successfully created entry with ID: " + myEntry.getId();
	}
	
	
	@GetMapping("/{MyId}")
	public JournalEntry getJournalEntryByID(@PathVariable Long MyId) {
		return journalentries.get(MyId);
		
	}
	
	@DeleteMapping("/{MyId}")
	public JournalEntry deleteJournalEntryById(@PathVariable Long MyId) {
		return journalentries.remove(MyId);
	}
	
	@PutMapping("/id/{id}")
	public JournalEntry updateJournalEntryById(@PathVariable Long id ,@RequestBody JournalEntry myEntry ) {
		return journalentries.put(id, myEntry);
	}

}
