# IT岗位求职记录系统 - Git与GitHub使用指南

## 前置条件
1. 安装Git：前往 [https://git-scm.com/downloads](https://git-scm.com/downloads) 下载并安装Git
   - 安装时使用默认设置即可
   - 安装完成后，可以在命令提示符(cmd)中输入`git --version`验证是否安装成功
2. 注册GitHub账号：前往 [https://github.com](https://github.com) 注册账号
   - ✓ 已完成

## 步骤1：初始化本地仓库

### 在已有的项目目录中初始化Git
```bash
# 进入项目目录
cd d:\项目\trae\it岗位求职记录系统

# 初始化Git仓库
git init

# 创建.gitignore文件（已创建）
# .gitignore文件已包含以下内容：
# - 编译输出目录bin/
# - 数据库文件jobs.db
# - IDE配置文件
# - 操作系统文件

# 添加所有文件到暂存区
git add .

# 提交到本地仓库
git commit -m "初始化IT岗位求职记录系统"
```

## 步骤2：在GitHub上创建远程仓库（详细步骤）

1. **登录GitHub账号**：打开浏览器，访问 [https://github.com](https://github.com) 并登录
2. **创建新仓库**：
   - 点击右上角的"+"号图标
   - 选择下拉菜单中的"New repository"选项
3. **填写仓库信息**：
   - **Repository name**: 输入仓库名称，建议使用 "job-tracker-system"
   - **Description**: 输入简短描述，例如 "IT岗位求职记录系统 - 用于记录和管理求职信息"
   - **Visibility**: 选择仓库可见性（Public 公开 或 Private 私有）
   - **Initialize this repository with**: 取消所有勾选（不要创建README、.gitignore或license文件，因为我们已有代码）
4. **完成创建**：点击页面底部的绿色"Create repository"按钮
5. **获取仓库URL**：创建成功后，页面会显示仓库的Git URL，请复制这个URL，格式类似于：`https://github.com/你的用户名/job-tracker-system.git`

## 步骤3：连接本地仓库与远程仓库（详细步骤）

1. **打开命令提示符(cmd)**：
   - 在Windows中，按下 Win + R，输入 `cmd`，然后按回车
   - 使用 `cd` 命令切换到项目目录：
     ```bash
     cd d:\项目\trae\it岗位求职记录系统
     ```

2. **初始化Git仓库**（如果尚未初始化）：
   ```bash
   git init
   ```

3. **配置Git用户名和邮箱**（第一次使用Git时需要）：
   ```bash
   git config --global user.name "你的GitHub用户名"
   git config --global user.email "你的GitHub邮箱"
   ```

4. **添加远程仓库地址**：
   ```bash
   git remote add origin https://github.com/littleboy1112/vigilant-octo-rotary-phone.git
   ```
   ✓ 已配置为用户提供的仓库URL

5. **推送本地代码到远程仓库**：
   ```bash
   # 推送并设置上游分支
   git push -u origin master
   ```
   
   **注意**：如果GitHub默认分支是main而不是master，请使用：
   ```bash
   git push -u origin main
   ```

6. **处理可能的错误**：
   - 如果提示需要身份验证，请输入你的GitHub用户名和密码/个人访问令牌
   - 如果遇到权限问题，请确保你的GitHub账号有权限推送到此仓库

## 步骤4：使用Trae AI进行代码管理（详细指南）

Trae AI是一个强大的AI驱动代码开发环境，可以高效管理和协作您的代码项目。以下是在Trae AI中进行代码管理的详细步骤：

### 1. 在Trae AI中克隆GitHub仓库

1. **打开Trae AI平台**
2. **使用克隆功能**：
   - 在主界面点击"Clone Repository"或类似选项
   - 在弹出的对话框中，粘贴您的GitHub仓库URL：
     ```
     https://github.com/littleboy1112/vigilant-octo-rotary-phone.git
     ```
   - 选择本地存储路径
   - 点击"Clone"开始克隆

### 2. 在Trae AI中的基本代码管理操作

#### 创建和切换分支
```bash
# 创建并切换到新功能分支
git checkout -b feature/new-feature

# 切换回主分支
git checkout master
# 或
git checkout main
```

#### 查看和提交更改
```bash
# 查看当前修改状态
git status

# 添加所有修改到暂存区
git add .

# 添加特定文件
git add src/com/liuzeyu/jobtracker/model/Job.java

# 提交更改，附带描述信息
git commit -m "添加新的岗位状态字段"
```

#### 推送和拉取代码
```bash
# 推送当前分支到远程仓库
git push

# 首次推送新分支时需要设置上游
git push --set-upstream origin feature/new-feature

# 从远程仓库拉取最新代码
git pull
```

#### 查看历史和差异
```bash
# 查看提交历史
git log

# 查看简洁的历史记录
git log --oneline

# 查看与上一次提交的差异
git diff HEAD~1 HEAD
```

### 3. 使用Trae AI的高级功能

- **代码搜索**：使用Trae AI的搜索功能快速定位代码
- **代码审查**：利用AI助手检查代码质量和潜在问题
- **自动补全**：享受智能代码补全功能提高开发效率
- **错误检测**：实时检测代码中的错误和问题

## 步骤5：常用Git命令速查

### 基本操作
- `git init`: 初始化仓库
- `git add <file>`: 添加文件到暂存区
- `git add .`: 添加所有文件到暂存区
- `git commit -m "message"`: 提交更改
- `git status`: 查看状态
- `git log`: 查看提交历史

### 远程操作
- `git remote add origin <url>`: 添加远程仓库
- `git push -u origin master`: 推送到远程仓库
- `git pull`: 从远程拉取
- `git clone <url>`: 克隆远程仓库

### 分支操作
- `git branch`: 查看分支
- `git branch <name>`: 创建分支
- `git checkout <name>`: 切换分支
- `git merge <name>`: 合并分支

## 步骤5：为项目添加README文件

为项目创建一个详细的README文件，可以让其他开发者更好地了解你的项目：

```bash
# 在项目根目录创建README.md文件
echo "# IT岗位求职记录系统

## 项目介绍
IT岗位求职记录系统是一个使用Java开发的桌面应用程序，用于记录和管理IT行业的求职信息。

## 功能特点
- 岗位信息的增删改查
- 数据持久化存储
- 图形用户界面
- 支持岗位状态跟踪

## 技术栈
- Java
- SQLite数据库
- Swing GUI框架

## 运行方式
1. 确保已安装JDK
2. 执行run.bat文件启动程序

## 项目链接
GitHub: https://github.com/littleboy1112/vigilant-octo-rotary-phone.git

## 作者
柳泽羽" > README.md

# 添加并提交README文件
git add README.md
git commit -m "添加项目README文件"
git push
```

## 步骤6：常见问题解答

### Q: Git push时提示权限错误怎么办？
**A:** 请确保你输入了正确的GitHub用户名和密码/个人访问令牌，并且你的账号有权限推送到该仓库。如果使用的是GitHub的双因素认证，需要使用个人访问令牌而不是密码。

### Q: 如何生成GitHub个人访问令牌？
**A:** 
1. 登录GitHub账号
2. 点击右上角头像，选择"Settings"
3. 左侧菜单选择"Developer settings" -> "Personal access tokens"
4. 点击"Generate new token"
5. 输入令牌描述，选择适当的权限（至少需要repo权限）
6. 点击"Generate token"，保存生成的令牌

### Q: 为什么我的代码没有出现在GitHub仓库中？
**A:** 请检查是否完成了以下步骤：
- 正确初始化了本地Git仓库
- 添加了所有文件到暂存区
- 提交了更改
- 正确添加了远程仓库地址
- 成功执行了git push命令

### Q: 如何在多台电脑上同步项目？
**A:** 在另一台电脑上：
1. 克隆仓库：`git clone https://github.com/littleboy1112/vigilant-octo-rotary-phone.git`
2. 进行修改后，使用`git add`、`git commit`和`git push`提交更改
3. 回到第一台电脑，使用`git pull`获取最新代码

## 注意事项
1. 请妥善保管GitHub账号信息和个人访问令牌
2. 敏感信息（如数据库密码等）不要提交到代码仓库
3. 定期从远程仓库拉取更新，保持代码同步
4. 重要功能开发建议创建新分支，完成后再合并到主分支
5. 提交前请确认代码能够正常编译和运行
6. 编写有意义的提交信息，便于日后查看历史记录