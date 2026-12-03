# Assignment 3 – Git Fundamentals and Collaboration

## 1. Create a Git repository for a student record application

The student record application is maintained in the `StudentRecordApp` folder. The HCL repository is the remote repository.

To create the project locally:

```bash
cd ~/HCL
mkdir -p "Assignment/Assignment 3/StudentRecordApp/src"
cd "Assignment/Assignment 3/StudentRecordApp"
git init
```

Add the project README, Java source files and `.gitignore`, then make the first commit:

```bash
git add .
git commit -m "Initial student record application"
```

## 2. Create a feature branch, implement a feature and merge

Feature: search for a student using the register number.

The feature is implemented in `StudentSearch.java`. The GitHub branch used for this work is `feature/student-search`. The branch was pushed and merged into `main` through a pull request.

Useful local commands:

```bash
git switch -c feature/student-search
git add .
git commit -m "Add student search feature"
git push -u origin feature/student-search
```

After reviewing and merging the pull request:

```bash
git switch main
git pull origin main
```

## 3. Create and resolve a deliberate merge conflict

A conflict can happen when two branches change the same lines in the same file.

Example: both branches edit the student application's `README.md` and change the project status line differently.

Branch A version:

```text
Project status: In progress
```

Branch B version:

```text
Project status: Ready for testing
```

To reproduce locally:

```bash
git switch main
git switch -c conflict-branch-a
# Edit README.md: Project status: In progress
git add README.md
git commit -m "Update project status from branch A"

git switch main
git switch -c conflict-branch-b
# Edit the same README.md line: Project status: Ready for testing
git add README.md
git commit -m "Update project status from branch B"

git switch conflict-branch-a
git merge conflict-branch-b
```

Git reports a conflict because both branches changed the same line. Open the file and remove the conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`). Keep the final agreed version:

```text
Project status: Ready for testing
```

Then complete the merge:

```bash
git add README.md
git commit -m "Resolve README merge conflict"
```

The conflict and resolution are documented in `conflict-resolution.md`.

## 4. Prepare a .gitignore for Java/Maven

The project uses a `.gitignore` file to avoid committing generated build files, IDE settings, logs and local environment files.

See `StudentRecordApp/.gitignore`.

## 5. Connect to a remote repository and demonstrate push and pull

The remote repository is:

`https://github.com/Indhupriyah/HCL.git`

For a new local clone:

```bash
git clone https://github.com/Indhupriyah/HCL.git
cd HCL
```

To connect an existing local repository:

```bash
git remote add origin https://github.com/Indhupriyah/HCL.git
git branch -M main
git push -u origin main
```

Push local commits:

```bash
git push origin main
```

Pull the latest remote changes:

```bash
git pull origin main
```

Check the remote and commit history:

```bash
git remote -v
git log --oneline --graph --all
git branch -a
```

## Files

- `StudentRecordApp/README.md` – application overview and run instructions
- `StudentRecordApp/src/Student.java` – student record class
- `StudentRecordApp/src/Main.java` – menu-driven application
- `StudentRecordApp/src/StudentSearch.java` – feature branch implementation
- `StudentRecordApp/.gitignore` – Java/Maven ignore rules
- `conflict-resolution.md` – conflict reproduction and resolution notes
- `sample-output.txt` – example terminal output

## Submission evidence

The repository URL, commit history, branch workflow and merge workflow can be viewed in GitHub. Terminal screenshots can be captured after running the commands above.
