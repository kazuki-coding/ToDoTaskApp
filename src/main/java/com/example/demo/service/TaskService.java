package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepository;

@Service
@Transactional
public class TaskService {

	private final TaskRepository repo;

	public TaskService(TaskRepository repo) {
		this.repo = repo;
	}

	public List<Task> findAll() {
		return repo.findAll();
	}

	public void add(String title, RedirectAttributes ra) {

		if (title == null || title.trim().isEmpty()) {

			ra.addFlashAttribute("taskTitleNullError", "※タスク名を入力して下さい");
			return;

		} else if (repo.findAll().stream().anyMatch(t -> t.getTitle().equals(title))) {

			ra.addFlashAttribute("taskTitleDoubleError", "タスク：\"" + title + "\"はすでに存在しています");
			return;
		}

		Task task = new Task(title);

		repo.save(task);
	}

	public void delete(Long id) {

		repo.deleteById(id);
	}

	public void completed(Long id) {

		Task task = repo.findById(id).get();
		task.setCompleted(true);
		task.setCompletedDate(LocalDate.now());

		repo.save(task);
	}

	public void redo(Long id) {

		Task task = repo.findById(id).get();
		task.setCompleted(false);
		task.setCompletedDate(null);

		repo.save(task);
	}
}
