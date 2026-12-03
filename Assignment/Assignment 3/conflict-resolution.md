# Deliberate Merge Conflict and Resolution

## Why the conflict occurs

Two branches start from the same version of `README.md`. Both edit the same project-status line, but choose different values.

- Branch A: `Project status: In progress`
- Branch B: `Project status: Ready for testing`

## Reproduce the conflict

Run these commands in the local StudentRecordApp repository, after the first commit:

```bash
git switch -c conflict-branch-a
# Change the status line in README.md to: Project status: In progress
git add README.md
git commit -m "Change status on branch A"

git switch main
git switch -c conflict-branch-b
# Change the same status line to: Project status: Ready for testing
git add README.md
git commit -m "Change status on branch B"

git switch conflict-branch-a
git merge conflict-branch-b
```

Git cannot automatically decide which version to keep and marks the file with conflict markers.

## Resolve the conflict

Open `README.md`. Choose the correct final line and delete all conflict markers. For this demonstration, keep:

```text
Project status: Ready for testing
```

Finish the merge:

```bash
git add README.md
git commit -m "Resolve README merge conflict"
```

Verify the result:

```bash
git status
git log --oneline --graph --all
```

Expected result: the working tree is clean and the merge commit appears in the history.
