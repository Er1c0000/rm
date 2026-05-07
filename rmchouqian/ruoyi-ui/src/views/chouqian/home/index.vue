<template>
  <div class="draw-home" style="padding: 32px;">
    <el-row :gutter="40">
      <!-- 综合评审小组抽签 -->
      <el-col :span="12">
        <h2 style="text-align:center;">综合评审小组抽签</h2>
        <el-form :inline="true" :model="reviewerForm" style="margin-bottom: 16px;">
          <el-form-item label="项目名称">
            <el-select v-model="reviewerForm.projectId" placeholder="请选择项目">
              <el-option v-for="item in reviewerProjects" :key="item.id" :label="item.name" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="人数设置">
            <el-input-number v-model="reviewerForm.count" :min="1" :max="20" :step="1" placeholder="默认3"></el-input-number>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="drawReviewer">抽取</el-button>
          </el-form-item>
        </el-form>
        <el-table :data="reviewerResult" style="width: 100%; margin-bottom: 10px;">
          <el-table-column prop="department" label="处室名称"/>
          <el-table-column prop="name" label="姓名"/>
          <el-table-column prop="phone" label="电话"/>
          <el-table-column prop="remark" label="备注"/>
          <el-table-column label="操作" width="80">
            <template slot-scope="scope">
              <el-button size="mini" @click="supplementReviewer(scope.row)">补抽</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-button type="success" @click="saveReviewerResult" style="width:100%;">保存</el-button>
      </el-col>

      <!-- 专家组抽签 -->
      <el-col :span="12">
        <h2 style="text-align:center;">专家组抽签</h2>
        <el-form :inline="true" :model="expertForm" style="margin-bottom: 16px;">
          <el-form-item label="项目名称">
            <el-select v-model="expertForm.projectId" placeholder="请选择项目">
              <el-option v-for="item in expertProjects" :key="item.id" :label="item.name" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="人数设置">
            <el-input-number v-model="expertForm.count" :min="1" :max="20" :step="1" placeholder="默认3"></el-input-number>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="drawExpert">抽取</el-button>
          </el-form-item>
        </el-form>
        <el-table :data="expertResult" style="width: 100%; margin-bottom: 10px;">
          <el-table-column prop="department" label="处室名称"/>
          <el-table-column prop="name" label="姓名"/>
          <el-table-column prop="phone" label="电话"/>
          <el-table-column prop="remark" label="备注"/>
          <el-table-column label="操作" width="80">
            <template slot-scope="scope">
              <el-button size="mini" @click="supplementExpert(scope.row)">补抽</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-button type="success" @click="saveExpertResult" style="width:100%;">保存</el-button>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { draw, supplement } from '@/api/chouqian/home'
import request from '@/utils/request'

export default {
  name: 'DrawHome',
  data() {
    return {
      reviewerForm: {
        projectId: '',
        count: 3
      },
      expertForm: {
        projectId: '',
        count: 3
      },
      reviewerProjects: [],
      expertProjects: [],
      reviewerResult: [],
      expertResult: []
    }
  },
  created() {
    this.loadProjects();
  },
  methods: {
    async loadProjects() {
      // 评审小组项目
      const reviewerRes = await request({
        url: '/chouqian/project/simple-list',
        method: 'get',
        params: { type: 'reviewer' }
      });
      this.reviewerProjects = reviewerRes.data || [];
      // 专家组项目
      const expertRes = await request({
        url: '/chouqian/project/simple-list',
        method: 'get',
        params: { type: 'expert' }
      });
      this.expertProjects = expertRes.data || [];
    },
    async drawReviewer() {
      if (!this.reviewerForm.projectId) {
        this.$message.warning('请选择项目名称');
        return;
      }
      const res = await draw({ projectId: this.reviewerForm.projectId, count: this.reviewerForm.count });
      this.reviewerResult = res.data || [];
    },
    async supplementReviewer(row) {
      const res = await supplement({ projectId: this.reviewerForm.projectId, count: 1 });
      if (res.data && res.data.length) {
        this.reviewerResult.push(res.data[0]);
      }
    },
    async saveReviewerResult() {
      // TODO: 调用保存接口
      this.$message.success('保存成功（示例）');
    },
    async drawExpert() {
      if (!this.expertForm.projectId) {
        this.$message.warning('请选择项目名称');
        return;
      }
      const res = await draw({ projectId: this.expertForm.projectId, count: this.expertForm.count });
      this.expertResult = res.data || [];
    },
    async supplementExpert(row) {
      const res = await supplement({ projectId: this.expertForm.projectId, count: 1 });
      if (res.data && res.data.length) {
        this.expertResult.push(res.data[0]);
      }
    },
    async saveExpertResult() {
      // TODO: 调用保存接口
      this.$message.success('保存成功（示例）');
    }
  }
}
</script>

<style scoped>
.draw-home {
  background: #fff;
  border: 1px solid #eee;
  border-radius: 8px;
  margin: 32px auto;
  max-width: 1200px;
  min-height: 600px;
  box-shadow: 0 2px 8px #f0f1f2;
  padding: 32px;
}
h2 {
  margin-bottom: 16px;
}
</style>