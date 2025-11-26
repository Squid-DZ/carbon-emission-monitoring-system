<template>
  <el-date-picker
    v-bind="attrs"
    v-if="!props.panelSeparate"
    v-model="props.modelValue"
    @change="console.log(props.modelValue)"></el-date-picker>
  <div v-else :class="attrs.class" class="data-picker-separate">
    <el-date-picker
      type="date"
      placeholder="开始时间"
      class="date-start"
      v-model="props.modelValue[0]"
      @change="console.log(props.modelValue)"></el-date-picker>
    <span class="separator">{{ attrs["range-separator"] }}</span>
    <el-date-picker
      type="date"
      placeholder="结束时间"
      v-model="props.modelValue[1]"
      @change="console.log(props.modelValue)"
      class="date-end"></el-date-picker>
  </div>
</template>

<script lang="js" setup>
import { useAttrs, defineOptions,defineEmits,ref } from 'vue';
defineOptions({
    inheritAttrs: false
})
const attrs = useAttrs();
const props = defineProps({
    panelSeparate: {
        type: Boolean,
        default:false
    },
    modelValue:{
        type:Array,
        require:true
    }
})
</script>

<style scoped>
.data-picker-separate {
  display: flex;
  gap: 4px;
}
:deep(.date-start),
:deep(.date-end) {
  width: 50%;
  flex-shrink: 1;
}
.separator {
  color: grey;
  line-height: 2rem;
}
</style>
