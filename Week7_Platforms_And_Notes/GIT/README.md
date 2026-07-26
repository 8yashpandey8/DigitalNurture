# Master Git Commands & Workflows Guide

This document serves as a comprehensive reference for the Git operations and workflows utilized throughout the development of the Digital Nurture 5.0 Java FSE projects.

## 1. Initialization & Core Setup
Before starting development, the repository was initialized and connected to the remote origin.

```bash
# Initialize a brand new local repository
git init

# Or clone an existing remote repository to local
git clone https://github.com/8yashpandey8/DigitalNurture.git

# Set up global configuration (one-time setup)
git config --global user.name "Yash Pandey"
git config --global user.email "yash.pandey@example.com"
```

## 2. Staging & Committing (The Daily Cycle)
All code changes go through the working directory -> staging area -> local repository cycle.

```bash
# Check the status of modified/untracked files
git status

# Stage specific files, or use '.' to stage all modifications
git add .
# Alternatively: git add Week4_SpringREST/RESTWebServices/pom.xml

# Commit staged changes with a clear, descriptive message
git commit -m "feat(auth): implement JWT security filter chain"

# View the project history (graphical format)
git log --oneline --graph --all
```

## 3. Branching & Merging (Feature Workflow)
Directly pushing to `main` is an anti-pattern. Instead, we use feature branches for isolated development.

```bash
# Create and switch to a new feature branch
git checkout -b feature/jwt-authentication

# ... Perform development work ...
git add .
git commit -m "add login controller and JWT utility"

# Switch back to the main branch
git checkout main

# Merge the completed feature back into main
git merge feature/jwt-authentication

# Delete the feature branch locally once merged
git branch -d feature/jwt-authentication
```

## 4. Remote Operations & Collaboration
Synchronizing the local repository with GitHub.

```bash
# View configured remote servers
git remote -v

# Link local repository to a remote URL (if manually initialized)
git remote add origin https://github.com/8yashpandey8/DigitalNurture.git

# Push local commits to the remote main branch for the first time
git push -u origin main

# Fetch and merge latest changes from the remote team members
git pull origin main

# In case of merge conflicts:
# 1. Resolve conflicts manually in the IDE
# 2. git add .
# 3. git commit -m "fix: resolve merge conflicts in pom.xml"
```

## 5. Forking & Pull Requests (Open Source Contribution)
When contributing to a repository where you don't have write access (e.g., standard open-source projects or corporate upstream repos).

1. **Fork**: Click the "Fork" button on the upstream GitHub repository to create a personal copy.
2. **Clone**: `git clone https://github.com/YOUR_USERNAME/forked-repo.git`
3. **Upstream**: Add the original repo to keep your fork synced:
   `git remote add upstream https://github.com/ORIGINAL_OWNER/original-repo.git`
4. **Sync**: `git fetch upstream` -> `git merge upstream/main`
5. **PR**: Push your changes to your fork and click "New Pull Request" on GitHub.
