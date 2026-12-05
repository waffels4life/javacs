# Git Notes

## 1. File States

| State | Description |
|---|---|
| **Modified** | The file has been changed but the changes have not been staged yet. |
| **Untracked** | Git is not tracking the file yet. |
| **Staged** | The changes are added to the Staging Area and are ready to be committed. |

## 2. Inspecting Changes

| Command | Description |
|---|---|
| `git status` | Shows the current state of the working directory and staging area. |
| `git diff` | Shows unstaged changes (Working Directory vs. Staging Area). |
| `git diff --staged` | Shows staged changes (Staging Area vs. HEAD). |
| `git log` | Displays the commit history. |
| `git show <commit>` | Displays details of a specific commit. |

## 3. Restoring Changes

| Command | Description |
|---|---|
| `git restore <file>` | Discards unstaged changes by restoring the file in the Working Directory to match the Staging Area. |
| `git restore --staged <file>` | Unstages changes by restoring the Staging Area to match HEAD. |

**Important:**
- `git restore <file>` does not discard staged changes.
- `git restore --staged <file>` does not discard working directory changes.

## 4. Resetting Commits

`git reset` moves the current branch's HEAD to a previous commit. Its behavior depends on the selected mode.

| Command | HEAD | Staging Area | Working Directory |
|---|---|---|---|
| `git reset --soft HEAD~N` | Moves backward | Preserved | Preserved |
| `git reset --mixed HEAD~N` | Moves backward | Reset to HEAD | Preserved |
| `git reset --hard HEAD~N` | Moves backward | Reset to HEAD | Reset to HEAD |

- **`--soft`**: Removes commits from the current branch's history while keeping their changes staged.
- **`--mixed`**: Removes commits while keeping their changes unstaged. This is the default mode.
- **`--hard`**: Removes commits and discards changes from both the Staging Area and Working Directory.

**Warning:** `git reset --hard` can permanently discard uncommitted work and should be used carefully.

`N` represents the number of commits to move backward. For example, `

## 5. Stashing Changes

`git stash` temporarily saves uncommitted changes and restores the Working Directory to a clean state. It is useful when you need to switch tasks or branches without committing incomplete work.

| Command | Description |
|---|---|
| `git stash` | Stashes changes in tracked files. |
| `git stash push -m "message"` | Stashes changes with a descriptive message. |
| `git stash push -u -m "message"` | Stashes tracked and untracked files. |
| `git stash push -a -m "message"` | Stashes tracked, untracked, and ignored files. |
| `git stash list` | Lists all saved stashes. |
| `git stash show` | Shows a summary of the latest stash. |
| `git stash show -p` | Displays the full diff of the latest stash. |
| `git stash apply` | Applies the latest stash without removing it. |
| `git stash pop` | Applies the latest stash and removes it if successful. |
| `git stash drop 'stash@{N}'` | Deletes a specific stash. |
| `git stash clear` | Deletes all stashes. |
| `git stash branch <branch-name> 'stash@{N}'` | Creates a branch from the commit where the stash was originally created and applies the stash. |

**Important:**
- By default, `git stash` does not include untracked files. Use `-u` to include them.
- Use `-a` to include ignored files as well.
- `git stash apply` keeps the stash after applying it.
- `git stash pop` removes the stash only if applying it succeeds.
- Applying a stash does not automatically stage the restored changes or create a commit.
- Stash references are ordered from newest to oldest: `stash@{0}`, `stash@{1}`, etc.

**Handling Conflicts:**

If applying a stash causes conflicts:
1. Resolve the conflicts manually.
2. Stage the resolved files using `git add`.
3. Verify the result using `git status`.
4. The stash is normally retained when `git stash pop` fails due to conflicts.

**Note:** After resolving a conflict caused by `git stash pop`, do not run `pop` again. The changes have already been applied; inspect the stash list and remove the stash manually only after confirming everything is recovered.

## 6. Branching and Merging

A branch is a lightweight pointer to a commit. It allows developers to work on different features or fixes independently without directly modifying another branch's history.

### Branch Commands

| Command | Description |
|---|---|
| `git branch` | Lists local branches. |
| `git branch <branch-name>` | Creates a new branch without switching to it. |
| `git switch <branch-name>` | Switches to an existing branch. |
| `git switch -c <branch-name>` | Creates a new branch and switches to it. |
| `git branch -d <branch-name>` | Deletes a branch if it has been fully merged. |
| `git branch -D <branch-name>` | Force-deletes a branch, even if it has not been merged. |
| `git branch -a` | Lists both local and remote-tracking branches. |
| `git branch -r` | Lists remote-tracking branches. |
| `git branch -vv` | Lists local branches with their upstream branches and latest commit information. |
| `git branch -m <new-name>` | Renames the current branch. |
| `git branch -m <old-name> <new-name>` | Renames a specified local branch. |

**Important:**
- Creating a branch does not automatically switch to it.
- `git switch -c` creates and switches to a branch in one command.
- `git branch -d` protects against deleting a branch with unmerged changes.
- `git branch -D` bypasses that protection and should be used carefully.
- A branch is a movable pointer to a commit, not a separate copy of the project.
- Switching branches does not always require a clean Working Directory. However, Git may prevent the switch if uncommitted changes would be overwritten.

### Understanding HEAD

`HEAD` is a pointer that identifies the current position in the Git history. Normally, it points to the currently checked-out branch.

For example:

```text
A --- B --- C
              ↑
             main
              ↑
             HEAD
```

After switching to another branch:

```text
A --- B --- C
          ↑   ↑
        main feature
                ↑
               HEAD
```

**Important:**
- `HEAD` normally points to the current branch.
- The current branch points to its latest commit.
- Switching branches moves `HEAD` without modifying the other branches.

### Detached HEAD

A Detached HEAD state occurs when `HEAD` points directly to a commit instead of a branch.

| Command | Description |
|---|---|
| `git switch --detach <commit-hash>` | Checks out a specific commit without switching to a branch. |
| `git switch -c <branch-name>` | Creates a new branch from the current commit and switches to it. |

**Important:**
- In Detached HEAD state, new commits are not automatically associated with a branch.
- If you leave this state without creating a branch, commits made there may eventually become unreachable and be removed by Git's garbage collection.
- To preserve work created in Detached HEAD state, create a branch pointing to the new commit.

### Merging Branches

`git merge` integrates the changes from another branch into the currently checked-out branch.

| Command | Description |
|---|---|
| `git merge <branch-name>` | Merges the specified branch into the current branch. |
| `git merge --no-ff <branch-name>` | Creates a merge commit even when a fast-forward merge is possible. |
| `git merge --ff-only <branch-name>` | Allows the merge only if it can be completed as a fast-forward. |
| `git merge --abort` | Aborts an ongoing merge and attempts to restore the previous state. |
| `git merge --continue` | Continues the merge after conflicts have been resolved and staged. |

**Important:**
- Always switch to the target branch before merging.
- `git merge feature` merges `feature` into the current branch.
- A successful merge does not necessarily create a new commit; it depends on the merge strategy and history.

### Fast-forward Merge

A Fast-forward Merge occurs when the current branch has no independent commits beyond the point where the other branch diverged.

Git can simply move the current branch pointer forward without creating a new commit.

Example:

```text
Before:

A --- B --- C
              ↑
          main, feature

After:

A --- B --- C
              ↑
          main, feature
```

**Important:**
- No merge commit is created.
- The commit history remains linear.
- The current branch pointer moves to the latest commit of the merged branch.

### Three-way Merge

A Three-way Merge is used when two branches have diverged and both contain independent commits.

Git compares three points:
1. The common ancestor (Merge Base).
2. The latest commit of the current branch.
3. The latest commit of the branch being merged.

Git uses these three versions to combine the changes and normally creates a new merge commit.

**Important:**
- A merge commit has two parents in a standard two-branch merge.
- Both branches' histories are preserved.
- A Three-way Merge does not necessarily result in conflicts.

### Merge Conflicts

A Merge Conflict occurs when Git cannot automatically combine changes from different branches.

For example, if the same line has been modified differently in both branches, Git may not know which version to keep.

A conflicted file may contain markers like these:

```c
<<<<<<< HEAD
int age = 22;
=======
int age = 21;
>>>>>>> feature
```

| Marker | Description |
|---|---|
| `<<<<<<< HEAD` | Marks the beginning of the current branch's version. |
| `=======` | Separates the two conflicting versions. |
| `>>>>>>> feature` | Marks the end of the incoming branch's version. |

**Resolving Conflicts:**

1. Check the conflicted files using `git status`.
2. Open each conflicted file.
3. Decide which changes to keep or combine.
4. Remove all conflict markers.
5. Stage the resolved files using `git add`.
6. Complete the merge using `git commit` or `git merge --continue`.

**Important:**
- Conflicts are not limited to changes on exactly the same line. Overlapping or structurally incompatible changes can also cause conflicts.
- Git can automatically combine independent changes, even when they occur in the same file.
- All unresolved conflicts must be resolved before the merge can be completed.
- After resolving a conflict caused by a merge, do not run `git merge` again. Continue the existing merge instead.
- `git merge --abort` can be used to cancel an ongoing merge.

### Viewing Branch History

| Command | Description |
|---|---|
| `git log --oneline` | Displays commits in a compact, single-line format. |
| `git log --graph` | Displays the commit history as an ASCII graph. |
| `git log --all` | Shows commits reachable from all references, including branches. |
| `git log --oneline --graph --all` | Displays the complete branch history in a compact graphical format. |

**Important:**
- `--oneline` makes the output more compact.
- `--graph` visualizes branch divergence and merges.
- `--all` includes commits reachable from all references, not just the current branch.

