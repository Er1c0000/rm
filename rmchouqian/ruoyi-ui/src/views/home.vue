<template>
  <div class="app-container">
    <el-row :gutter="24">
      <!-- 询价小组抽签 -->
      <el-col :span="12">
        <div class="draw-panel">
          <h1 style="text-align:center;">询价小组抽签</h1>
          <el-form :inline="true" label-width="110px" style="margin-bottom: 10px">
            <el-form-item label="抽取人数设置：">
              <el-input-number v-model="reviewerForm.count" :min="1" :max="reviewerMaxCount" style="width: 120px" />
            </el-form-item>
            <el-form-item label="抽签项目名称：">
              <el-select v-model="reviewerForm.projectId" placeholder="请选择项目" style="width: 220px">
                <el-option v-for="item in reviewerProjects" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleReviewerDraw">抽取</el-button>
              <el-button type="success" @click="handleReviewerSupplement">补抽</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="reviewerResultList" style="width: 100%; margin-top: 10px">
            <el-table-column prop="department" label="处室名称" />
            <el-table-column prop="name" label="姓名" />
            <el-table-column prop="phone" label="电话" />
            <el-table-column prop="remark" label="备注" />
            <el-table-column label="操作" width="80">
              <template slot-scope="scope">
                <el-button size="mini" type="primary" @click="handleReviewerSupplementSingle(scope.row)">补抽</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-col>
      <!-- 专家组抽签 -->
      <el-col :span="12">
        <div class="draw-panel">
          <h1 style="text-align:center;">专家组抽签</h1>
          <el-form :inline="true" label-width="110px" style="margin-bottom: 10px">
            <el-form-item label="抽取人数设置：">
              <el-input-number v-model="expertForm.count" :min="1" :max="expertMaxCount" style="width: 120px" />
            </el-form-item>
            <el-form-item label="抽签项目名称：">
              <el-select v-model="expertForm.projectId" placeholder="请选择项目" style="width: 220px">
                <el-option v-for="item in expertProjects" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleExpertDraw">抽取</el-button>
              <el-button type="success" @click="handleExpertSupplement">补抽</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="expertResultList" style="width: 100%; margin-top: 10px">
            <el-table-column prop="department" label="处室名称" />
            <el-table-column prop="name" label="姓名" />
            <el-table-column prop="phone" label="电话" />
            <el-table-column prop="remark" label="备注" />
            <el-table-column label="操作" width="80">
              <template slot-scope="scope">
                <el-button size="mini" type="primary" @click="handleExpertSupplementSingle(scope.row)">补抽</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { draw, supplement } from '@/api/chouqian/home'
import request from '@/utils/request'

export default {
  name: 'Home',
  data() {
    return {
      reviewerForm: {
        projectId: '',
        count: 1
      },
      expertForm: {
        projectId: '',
        count: 1
      },
      reviewerProjects: [],
      expertProjects: [],
      reviewerResultList: [],
      expertResultList: [],
      reviewerMaxCount: 20,
      expertMaxCount: 20
    }
  },
  created() {
    this.loadProjects()
  },
  methods: {
    loadProjects() {
      // 获取所有项目，区分类型
      request({ url: '/chouqian/project/list', method: 'get' }).then(res => {
        if (res && res.rows) {
          this.reviewerProjects = res.rows.filter(p => p.type === 'reviewer')
          this.expertProjects = res.rows.filter(p => p.type === 'expert')
        }
      })
    },
    handleReviewerDraw() {
      if (!this.reviewerForm.projectId || !this.reviewerForm.count) {
        this.$message.error('请选择项目并输入人数')
        return
      }
      draw({ projectId: this.reviewerForm.projectId, count: this.reviewerForm.count }).then(res => {
        if (res.code === 200) {
          this.reviewerResultList = res.data
          this.$message.success('抽签成功')
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    handleReviewerSupplement() {
      if (!this.reviewerForm.projectId || !this.reviewerForm.count) {
        this.$message.error('请选择项目并输入人数')
        return
      }
      supplement({ projectId: this.reviewerForm.projectId, count: this.reviewerForm.count }).then(res => {
        if (res.code === 200) {
          this.reviewerResultList = res.data
          this.$message.success('补抽成功')
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    handleReviewerSupplementSingle(row) {
      // 单人补抽可根据业务扩展
      this.handleReviewerSupplement()
    },
    handleExpertDraw() {
      if (!this.expertForm.projectId || !this.expertForm.count) {
        this.$message.error('请选择项目并输入人数')
        return
      }
      draw({ projectId: this.expertForm.projectId, count: this.expertForm.count }).then(res => {
        if (res.code === 200) {
          this.expertResultList = res.data
          this.$message.success('抽签成功')
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    handleExpertSupplement() {
      if (!this.expertForm.projectId || !this.expertForm.count) {
        this.$message.error('请选择项目并输入人数')
        return
      }
      supplement({ projectId: this.expertForm.projectId, count: this.expertForm.count }).then(res => {
        if (res.code === 200) {
          this.expertResultList = res.data
          this.$message.success('补抽成功')
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    handleExpertSupplementSingle(row) {
      // 单人补抽可根据业务扩展
      this.handleExpertSupplement()
    }
  }
}
</script>

<style scoped>
.draw-panel {
  background: #fff;
  padding: 32px 24px 24px 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px #f0f1f2;
  margin-bottom: 24px;
}
</style> 