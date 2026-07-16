# Git Commands & Workflow

## Initialization & Basic Commands
```bash
# Initialize repo
git init

# Clone existing repo
git clone https://github.com/user/repo.git

# Stage and Commit
git add .
git commit -m "feat: implement JWT authentication"

# View history
git log --oneline --graph
```

## Branching & Merging Workflow
```bash
# Create feature branch
git checkout -b feature/user-profile

# Make changes...
git add .
git commit -m "add user profile component"

# Switch back to main
git checkout main

# Merge feature branch into main
git merge feature/user-profile
```

## Remote Operations
```bash
# Add remote
git remote add origin https://github.com/user/dn5-submission.git

# Push to branch
git push -u origin main

# Pull latest changes
git pull origin main
```
